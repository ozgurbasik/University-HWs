using LinearAlgebra, Zygote, ForwardDiff, Printf
using CSV, DataFrames
using StatsBase: mean
using Parameters
using Distributions
using Random
using Flux
using MLUtils
using NNlib  
using Random
using PyCall 




#### ----- ###
#### Before getting started you should write your student_number in integer format
const student_number::Int64 = 14662302929
### ---- ###
## In this HW you are on your own, 

# Step 1: Load and Preprocess the Data
function load_data(file_path)
    df = CSV.read(file_path, DataFrame)
    # Preprocess data here (e.g., handle missing values, encoding categorical variables, etc.)
    # For simplicity, we assume the dataset has been preprocessed
    return df
end

# Step 2: Define Neural Network Architecture
function build_model(input_size, output_size)
    model = Chain(
        Dense(input_size, 64, relu),
        Dense(64, output_size)
    )
    return model
end

# Step 3: Training Loop
function train_model(model, train_data, optimizer, loss_function, epochs)
    losses = []
    for epoch in 1:epochs
        Flux.train!(loss_function, Flux.params(model), train_data, optimizer)
        loss = evaluate_model(model, train_data, loss_function)
        push!(losses, loss)
    end
    return losses
end

# Step 4: Evaluation
function evaluate_model(model, data, loss_function)
    loss = mean(loss_function(model, data...))
    return loss
end

# Step 5: Experimentation Setup
function run_experiment(train_data, test_data, input_size, output_size, epochs)
    # Experiment 1: Baseline Setup
    model1 = build_model(input_size, output_size)
    optimizer1 = ADAM()
    loss_function = Flux.Losses.mse
    losses1 = train_model(model1, train_data, optimizer1, loss_function, epochs)
    loss1 = evaluate_model(model1, test_data, loss_function)
    
    # Experiment 2: Complex Architecture
    model2 = build_model(input_size, output_size)
    # Add more layers or change layer sizes for complexity
    optimizer2 = ADAM()
    losses2 = train_model(model2, train_data, optimizer2, loss_function, epochs)
    loss2 = evaluate_model(model2, test_data, loss_function)
    
    # Experiment 3: Optimization Algorithm Variation
    model3 = build_model(input_size, output_size)
    optimizer3 = SGD()
    losses3 = train_model(model3, train_data, optimizer3, loss_function, epochs)
    loss3 = evaluate_model(model3, test_data, loss_function)
    
    return loss1, loss2, loss3, losses1, losses2, losses3
end

# Step 6: Report Generation
function generate_report(losses)
    # Generate report summarizing the experiments and results
    loss1, loss2, loss3, losses1, losses2, losses3 = losses
    
    println("Experiment 1: Baseline Setup")
    println("Final Loss: ", loss1)
    println()
    
    println("Experiment 2: Complex Architecture")
    println("Final Loss: ", loss2)
    println()
    
    println("Experiment 3: Optimization Algorithm Variation")
    println("Final Loss: ", loss3)
    println()
    
    # Plot learning curves
    plot_losses(losses1, losses2, losses3)
end

# Helper function to plot learning curves
function plot_losses(losses1, losses2, losses3)
    plot(
        plot(1:length(losses1), losses1, label="Baseline Setup", xlabel="Epoch", ylabel="Loss", legend=:bottomright),
        plot(1:length(losses2), losses2, label="Complex Architecture", xlabel="Epoch", ylabel="Loss", legend=:bottomright),
        plot(1:length(losses3), losses3, label="Optimization Algorithm Variation", xlabel="Epoch", ylabel="Loss", legend=:bottomright),
        layout=(3,1)
    )
end

# Main function
function main()
    # Load data
    train_data = load_data("train.csv")
    test_data = load_data("test.csv")
    input_size = # Define input size based on dataset
    output_size = # Define output size based on dataset
    epochs = 100
    
    # Run experiments
    losses = run_experiment(train_data, test_data, input_size, output_size, epochs)
    
    # Generate report
    generate_report(losses)
end

# Run main function
main()
