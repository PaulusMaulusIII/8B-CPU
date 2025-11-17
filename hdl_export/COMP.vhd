LIBRARY ieee;
USE ieee.std_logic_1164.all;
USE ieee.numeric_std.all;

ENTITY COMP IS
  	PORT (
    		INSTR, I  : in std_logic_vector(7 downto 0);
		O     : out std_logic
	);
END COMP;

ARCHITECTURE BEHAVIOR OF COMP IS
  	SIGNAL mode : std_logic_vector(2 downto 0);
BEGIN
  	mode <= INSTR(2 downto 0);
  
PROCESS (mode, I)
BEGIN
	CASE mode IS
		WHEN "000" => -- NEVER
			O <= '0';
		
		WHEN "001" => -- = 0
			IF I = "00000000" THEN
				O <= '1';
			ELSE
				O <= '0';
			END IF;
		
		WHEN "010" => -- != 0
			IF I /= "00000000" THEN
				O <= '1';
			ELSE
				O <= '0';
			END IF;
		
		WHEN "011" => -- > 0
			IF SIGNED(I) > 0 THEN
				O <= '1';
			ELSE
				O <= '0';
			END IF;
		
		WHEN "100" => -- >= 0
			IF SIGNED(I) >= 0 THEN
				O <= '1';
			ELSE
				O <= '0';
			END IF;
		
		WHEN "101" => -- <= 0
			IF SIGNED(I) <= 0 THEN
				O <= '1';
			ELSE
				O <= '0';
			END IF;
		
		WHEN "110" => -- < 0
			IF SIGNED(I) < 0 THEN
				O <= '1';
			ELSE
				O <= '0';
			END IF;
		
		WHEN "111" => -- ALWAYS
			O <= '1';
		
		WHEN OTHERS =>
			O <= '0';
	END CASE;
END PROCESS;
END BEHAVIOR;