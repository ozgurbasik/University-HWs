// Basic D Flip-Flop

module d_ff (
    input logic clk,   // Clock input
    input logic d,     // Data input
    output logic q     // Data output
);
    always_ff @(posedge clk) begin
        q <= d;        // On rising edge of clock, store 'd' into 'q'
    end
endmodule

//  Resettable D Flip-Flop

module d_ff_reset (
    input logic clk,    // Clock input
    input logic rst,    // Asynchronous reset input
    input logic d,      // Data input
    output logic q      // Data output
);
    always_ff @(posedge clk or posedge rst) begin
        if (rst)
            q <= 0;    // If reset is high, set q to 0
        else
            q <= d;    // Otherwise, store 'd' into 'q' on rising edge of clock
    end
endmodule


//D Flip-Flop with Enable

module d_ff_enable (
    input logic clk,    // Clock input
    input logic en,     // Enable signal
    input logic d,      // Data input
    output logic q      // Data output
);
    always_ff @(posedge clk) begin
        if (en)
            q <= d;    // If enable is high, store 'd' into 'q'
    end
endmodule

//D Latch

module d_latch (
    input logic clk,    // Clock input (can be thought of as enable for the latch)
    input logic d,      // Data input
    output logic q      // Data output
);
    always_comb begin
        if (clk)
            q = d;     // When clock is high, update 'q' with 'd'
        // When clock is low, 'q' retains its previous value (latched)
    end
endmodule


// 1 bit adder


module full_adder (
    input logic a,    // First 1-bit input
    input logic b,    // Second 1-bit input
    input logic cin,  // Carry-in
    output logic sum, // Sum output
    output logic cout // Carry-out output
);
    logic p, g; // Internal signals for sum and carry generation

    // Logic for full-adder
    assign p = a ^ b;        // Partial sum (a XOR b)
    assign sum = p ^ cin;    // Final sum (p XOR cin)
    assign g = a & b;        // Carry generate (a AND b)
    assign cout = g | (p & cin); // Final carry-out
endmodule


//Multi-bit Adder

module adder_4bit (
    input logic [3:0] a,  // 4-bit input A
    input logic [3:0] b,  // 4-bit input B
    input logic cin,      // Carry-in
    output logic [3:0] sum, // 4-bit Sum output
    output logic cout     // Carry-out
);
    logic [3:0] carry; // Intermediate carry signals

    // Chain of full adders for each bit
    full_adder FA0 (.a(a[0]), .b(b[0]), .cin(cin), .sum(sum[0]), .cout(carry[0]));
    full_adder FA1 (.a(a[1]), .b(b[1]), .cin(carry[0]), .sum(sum[1]), .cout(carry[1]));
    full_adder FA2 (.a(a[2]), .b(b[2]), .cin(carry[1]), .sum(sum[2]), .cout(carry[2]));
    full_adder FA3 (.a(a[3]), .b(b[3]), .cin(carry[2]), .sum(sum[3]), .cout(cout));
endmodule

//Adder-Subtractor

module adder_subtractor_4bit (
    input logic [3:0] a,  // 4-bit input A
    input logic [3:0] b,  // 4-bit input B
    input logic sub,      // Subtract control (1 for subtraction)
    output logic [3:0] result, // 4-bit result
    output logic cout     // Carry-out (borrow if subtracting)
);
    logic [3:0] b_in;     // Modified B input for subtraction

    // XOR B with the subtract control (sub)
    assign b_in = b ^ {4{sub}};
    // Add A, B_in, and the subtract control (acts as carry-in for subtract)
    assign {cout, result} = a + b_in + sub;
endmodule


//Comparator

module comparator_4bit (
    input logic [3:0] a, // 4-bit input A
    input logic [3:0] b, // 4-bit input B
    output logic equal,  // 1 if A == B
    output logic a_greater, // 1 if A > B
    output logic b_greater  // 1 if B > A
);
    assign equal = (a == b);
    assign a_greater = (a > b);
    assign b_greater = (a < b);
endmodule


//ALU (Arithmetic Logic Unit)

module alu_4bit (
    input logic [3:0] a, // 4-bit input A
    input logic [3:0] b, // 4-bit input B
    input logic [1:0] op, // 2-bit operation selector
    output logic [3:0] result, // 4-bit result
    output logic carry_out     // Carry-out for arithmetic operations
);
    always_comb begin
        case(op)
            2'b00: {carry_out, result} = a + b;   // Addition
            2'b01: {carry_out, result} = a - b;   // Subtraction
            2'b10: result = a & b;   // AND operation
            2'b11: result = a | b;   // OR operation
            default: result = 4'b0000;
        endcase
    end
endmodule


//Shifter

module shifter_4bit (
    input logic [3:0] a, // 4-bit input
    input logic [1:0] shift_amount, // Shift amount (0-3)
    input logic dir,   // Shift direction (0 = left, 1 = right)
    output logic [3:0] result // 4-bit shifted result
);
    always_comb begin
        if (dir == 1'b0)
            result = a << shift_amount; // Shift left
        else
            result = a >> shift_amount; // Shift right
    end
endmodule

//Multiplexer

module mux_4to1 (
    input logic [3:0] d0, d1, d2, d3, // 4-bit inputs
    input logic [1:0] sel,  // 2-bit select signal
    output logic [3:0] y    // 4-bit output
);
    always_comb begin
        case(sel)
            2'b00: y = d0;
            2'b01: y = d1;
            2'b02: y = d2;
            2'b03: y = d3;
            default: y = 4'b0000;
        endcase
    end
endmodule

//Shift Register with Parallel Load

module shift_register (
    input logic clk,         // Clock signal
    input logic [3:0] d,     // Parallel input data
    input logic load,        // Load enable
    input logic shift,       // Shift enable
    input logic dir,         // Shift direction (0 = left, 1 = right)
    output logic [3:0] q     // Shift register output
);
    always_ff @(posedge clk) begin
        if (load)
            q <= d; // Load parallel data
        else if (shift) begin
            if (dir == 1'b0)
                q <= q << 1; // Shift left
            else
                q <= q >> 1; // Shift right
        end
    end
endmodule

//RAM

module ram (
    input logic [1:0] addr, // 2-bit address
    input logic [3:0] data_in, // 4-bit data input
    input logic we,         // Write enable
    input logic clk,        // Clock
    output logic [3:0] data_out // 4-bit data output
);
    logic [3:0] mem [0:3]; // 4x4 memory array

    always_ff @(posedge clk) begin
        if (we)
            mem[addr] <= data_in; // Write data to memory
        else
            data_out <= mem[addr]; // Read data from memory
    end
endmodule


// Multiported Memories

module dual_port_ram (
    input logic clk,
    input logic [1:0] addr_a, addr_b, // Addresses for port A and B
    input logic [3:0] data_in_a, data_in_b, // Data inputs for port A and B
    input logic we_a, we_b, // Write enables for port A and B
    output logic [3:0] data_out_a, data_out_b // Data outputs for port A and B
);
    logic [3:0] mem [0:3]; // 4x4 memory array

    // Port A operations
    always_ff @(posedge clk) begin
        if (we_a)
            mem[addr_a] <= data_in_a; // Write on port A
        else
            data_out_a <= mem[addr_a]; // Read on port A
    end

    // Port B operations
    always_ff @(posedge clk) begin
        if (we_b)
            mem[addr_b] <= data_in_b; // Write on port B
        else
            data_out_b <= mem[addr_b]; // Read on port B
    end
endmodule


