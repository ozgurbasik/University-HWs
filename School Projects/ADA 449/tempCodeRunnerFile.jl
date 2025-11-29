function f(x::Vector)
    return (x[2] - x[1]^3)^4 + 10*(x[1] - x[2]^2)^2 + (x[3] - 1)^2 - 1
end

function gradient_descent(f, initial_point, l_rate, steps)
    point = initial_point
    for i in 1:steps
        ∇f = ForwardDiff.gradient(f, point)
        point -= l_rate * ∇f
    end
    return point, f(point[1], point[2], point[3])
end

points = [[0.0, 0.0, 0.0], [1.0, -1.0, 1.0], [-1.0, 1.0, -1.0]]

l_rate = 0.01
steps = 1000

for initial_point in points
    min_point, min_value = gradient_descent(f, initial_point, l_rate, steps)
    println("Initial point: $initial_point, Minimum point: $min_point, Minimum value: $min_value")
end