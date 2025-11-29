using Pkg
#Pkg.add("ForwardDiff")
using LinearAlgebra
using Zygote
using ForwardDiff
## Your student number here!!!
const std_number::Int = 14662039292
##------------------------------------------------Q5------------------------------------------------------------------
println("--------------------Q5 Start-------------------")
function g(x::Vector)
    return x[1]^4 - x[1]^3 + x[2]^4 - x[2]^3
end

function gradient_descent(point, l_rate, steps)
    cur_point = point
    for _ in 1:steps
        grad = ForwardDiff.gradient(g, cur_point)
        cur_point .-= l_rate .* grad
    end
    return cur_point, g(cur_point)
end

test_points = [[0.0, 0.0], [1.0, -1.0], [2.0, 2.0], [-0.5, 1.5]]
test_l_rates = [0.1, 0.5, 1.0, 2.0]

for point in test_points
    for l_rate in test_l_rates
        min_point, min_value = gradient_descent(point, l_rate, 1000)
        println("point: $point, l_rate: $l_rate, minpoint: $min_point, Min value: $min_value")
    end
end
println("--------------------Q5 End-------------------")
##------------------------------------------------Q7------------------------------------------------------------------
println("--------------------Q7 Start-------------------")
function f(x::Vector)
    return (x[2] - x[1]^3)^4 + 10*(x[1] - x[2]^2)^2 + (x[3] - 1)^2 - 1
end

function gradient_descent(f, initial_point, l_rate, steps)
    point = initial_point
    for i in 1:steps
        ∇f = ForwardDiff.gradient(f, point)
        point -= l_rate * ∇f
    end
    return point, f(point)
end

points = [[0.0, 0.0, 0.0], [1.0, -1.0, 1.0], [-1.0, 1.0, -1.0]]

l_rate = 0.01
steps = 1000

for initial_point in points
    min_point, min_value = gradient_descent(f, initial_point, l_rate, steps)
    println("Initial point: $initial_point, Minimum point: $min_point, Minimum value: $min_value")
end
println("--------------------Q7 End-------------------")

