### Dear Comrade, in this HW you have two tasks
### You shall now implement quadratic search method for finding minima of a fucntion

### Run the following part to see if there is any package that you need to install
### if something goes wrong, watch the error message and install the needed package by 
### Pkg.add("missing_package")
### import Pkg; Pkg.add("BSON")
using Pkg
using BSON
import Base: isapprox
using Test
### Run the following function as it is needed for comparison purposses
function isapprox((a,b)::Tuple{T, T}, (c,d)::Tuple{L, L}; rtol = 1e-2) where {T <: Real, L <: Real}
    return abs(a-c) < rtol && abs(b-d) < rtol
end
###
###  
### Scroll down for yourHW
### Before getting started you should write your student_number in integer format
const student_number::Int64 = 14662039292 ## <---replace 0 by your student_number 
###
###
###

function find_minimum_quadratic_search(f::Function, 
    x_1::Real, 
    x_3::Real; 
    max_iter::Int = 100, )::Tuple{Float64, Float64}
    iter = 0
    ## Beginning of the function ##
    ## Your code goes here your function should return a tuple of the form α, f(α),
    x_2 = (x_1 + x_3) / 2
    
    f_1 = f(x_1)
    f_2 = f(x_2)
    f_3 = f(x_3)
    
    while (x_3 - x_1) > 1e-5 && iter < max_iter
        ## (x2,x3)f1 --  (x3,x1)f2 -- (x1,x2)f3
        a1 = (1/2) * ((x_2^2 - x_3^2) * f_1 + (x_3^2 - x_1^2) * f_2 + (x_1^2 - x_2^2) * f_3) / ((x_2 - x_3) * f_1 + (x_3 - x_1) * f_2 + (x_1 - x_2) * f_3) 
        f_a1 = f(a1)
    ## -------------------------------
   if a1 < x_2 
    if f_a1 < f_2
        x_3 = x_2
        x_2 = a1
        f_3 = f_2
        f_2 = f_a1
    else
        x_1 = a1
        f_1 = f_a1
        
        end
    else
        if f_a1 < f_2
        x_1 = x_2
        x_2 = a1
        f_1 = f_2
        f_2 = f_a1
    else
        x_3= a1
        f_3=f_a1
        end
    end
    iter += 1
end
return (x_2, f(x_2))::Tuple{Float64, Float64}
## -------------------------------         
## Hi comrade!    
## ------------------------------- 
## where α is the point where the minimum is attained.
end

## Before going to unit_test run the next cell see what ya doin?
find_minimum_quadratic_search(x->x^2-1, 0.0, pi)
### 

## Unit test for bisection ###
function unit_test_for_quadratic_search()
    @assert student_number != 0 "Mind your student number please!!!!"
    @assert isa(find_minimum_quadratic_search(x->x^2 , -1, 1), Tuple{Float64, Float64}) "Return type should be a tuple of Float64s"
    try
        @assert isapprox(find_minimum_quadratic_search(x->x^2 -1 , -1, 1), (0.0, -1.0); rtol = 1e-2)
        @assert isapprox(find_minimum_quadratic_search(x->-sin(x), 0.0, pi), (pi/2, -1.0); rtol = 1e-2)
        @assert isapprox(find_minimum_quadratic_search(x->x^4+x^2+x, -1, 1; max_iter = 1000), (-0.3859, -0.2148); rtol = 1e-2)              
    catch AssertionError
        @info "Something went wrong buddy checkout your implementation"
        throw(AssertionError)
    end
    @info "This is it pal!!!!, you are done!!!"
    return 1
end

## Run the unit_test_for_bisection to see if your doing goood!!!
unit_test_for_quadratic_search()
###

#### Seems that we are done here congrats comrade, you have completed this task successsssfuly.

##### No need to run anything below!!!!
if abspath(PROGRAM_FILE) == @__FILE__

    G::Int64 = unit_test_for_quadratic_search()
    dict_ = Dict("std_ID"=>student_number, "G"=>G)
    try
        BSON.@save "$(student_number).res" dict_ 
        catch Exception 
            println("something went wrong with", Exception)
    end
end



