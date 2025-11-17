LIBRARY ieee;
USE ieee.std_logic_1164.all;
USE ieee.numeric_std.all; 

ENTITY ALU IS
  PORT (
	INSTR	: in std_logic_vector(7 downto 0);
	A, B		: in std_logic_vector(7 downto 0);
	O		: out std_logic_vector(7 downto 0)
    );
END ALU;


ARCHITECTURE behavior OF ALU IS
	SIGNAL op	: std_logic_vector(3 downto 0);
	SIGNAL o_val : bit_vector(7 downto 0);
BEGIN
	op <= INSTR(3 downto 0);
	PROCESS(A, B, op)
	BEGIN
		CASE op IS
			WHEN x"0" => -- AND
				O <= A AND B;
			WHEN x"1" => -- OR
				O <= A OR B;
			WHEN x"2" => -- NAND
				O <= A NAND B;
			WHEN x"3" => -- NOR
				O <= A NOR B;
			WHEN x"4" => -- XOR
				O <= A XOR B;
			WHEN x"5" => -- ADD
				O <= std_logic_vector(signed(A) + signed(B));
			WHEN x"6" => -- SUB
				O <= STD_LOGIC_VECTOR(signed(A) - signed(B));
			WHEN x"7" => -- MUL
				O <= STD_LOGIC_VECTOR(signed(A(3 DOWNTO 0)) * signed(B(3 DOWNTO 0)));
			WHEN x"8" => -- DIV
				IF UNSIGNED(B) /= 0 THEN
					O <= STD_LOGIC_VECTOR(signed(A) / signed(B));
				ELSE
					O <= (OTHERS => '0');  -- Handle division by zero
			END IF;
			WHEN x"9" => -- RSHIFT
				O <= STD_LOGIC_VECTOR(SHIFT_RIGHT(UNSIGNED(A), 1));  -- Shift right by 1
			WHEN x"a" => -- LSHIFT
				O <= STD_LOGIC_VECTOR(SHIFT_LEFT(UNSIGNED(A), 1));   -- Shift left by 1
			WHEN x"b" => -- COPY A
				O <= A;
			WHEN x"c" => -- INCREMENT
				O <= STD_LOGIC_VECTOR(signed(A) + 1);
			WHEN x"d" => -- DECREMENT
				O <= STD_LOGIC_VECTOR(signed(A) - 1);
			WHEN OTHERS =>
				O <= (OTHERS => '0');
		END CASE;
    END PROCESS;
END behavior;
