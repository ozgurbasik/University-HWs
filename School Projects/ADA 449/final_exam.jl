using LinearAlgebra, Zygote, ForwardDiff, Printf

const student_number::Int64 = 14662039292  ## <---replace 0 by your student_number 


f(x) = x - cos(x)^2
f_prime(x) = 1 + sin(2x)
f_double_prime(x) = 2 * cos(2x)

function newtons_method(x0, iterations)
    x = x0
    for i in 1:iterations
        x = x - f_prime(x) / f_double_prime(x)
    end
    return x
end

x1 = 1.0
iterations = 4
x5 = newtons_method(x1, iterations)

println("x5: ", x5)


# No need to run below.
if abspath(PROGRAM_FILE) == @__FILE__
    @assert student_number != 0
    println("Seems everything is ok!!!")
end
