LIBRARY ieee;
USE ieee.std_logic_1164.all;

ENTITY INSTR_DEC IS
  PORT (
	INSTR						: in std_logic_vector(7 downto 0);
	IMMEDIATE, COPY, COMPUTE, COMPARE	: out std_logic
    );
END INSTR_DEC;

ARCHITECTURE behavior OF INSTR_DEC IS
	SIGNAL mode	: std_logic_vector(1 downto 0);
BEGIN
	mode <= INSTR(7 downto 6);
	PROCESS (mode)
	BEGIN
		CASE mode IS
			WHEN "00" =>
				IMMEDIATE <= '1';
				COPY 	<= '0';
				COMPUTE	<= '0';
				COMPARE	<= '0';
			WHEN "01" =>
				IMMEDIATE <= '0';
				COPY 	<= '1';
				COMPUTE	<= '0';
				COMPARE	<= '0';
			WHEN "10" =>
				IMMEDIATE <= '0';
				COPY 	<= '0';
				COMPUTE	<= '1';
				COMPARE	<= '0';
			WHEN "11" =>
				IMMEDIATE <= '0';
				COPY 	<= '0';
				COMPUTE	<= '0';
				COMPARE	<= '1';
			WHEN OTHERS =>
				IMMEDIATE <= '0';
				COPY 	<= '0';
				COMPUTE	<= '0';
				COMPARE	<= '0';
		END CASE;
	END PROCESS;
END behavior;
