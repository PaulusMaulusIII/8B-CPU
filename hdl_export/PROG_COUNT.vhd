LIBRARY ieee;
USE ieee.std_logic_1164.all;
USE ieee.std_logic_unsigned.all;

ENTITY PROG_COUNT IS
  PORT (
    CLK  		: in std_logic;
    MODE		: in std_logic_vector(1 downto 0);
    OVRD_VAL   : in std_logic_vector(7 downto 0);
    VAL    	: out std_logic_vector(7 downto 0)
  );
END PROG_COUNT;

ARCHITECTURE BEHAVIOR OF PROG_COUNT IS
  signal count : std_logic_vector(7 downto 0) := (others => '0');
BEGIN

	PROCESS(CLK, MODE)
	BEGIN
		IF rising_edge(CLK) THEN
			CASE MODE IS
				WHEN "00" =>
					count <= count + 1;
				WHEN "01" =>
					count <= count + 2;
				WHEN "10" =>
					count <= OVRD_VAL;
				WHEN "11" =>
					count <= count;
				WHEN OTHERS =>
					
			END CASE;
		END IF;
	END PROCESS;
  
	VAL <= count;

END BEHAVIOR;