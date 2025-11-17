LIBRARY ieee;
USE ieee.std_logic_1164.all;

ENTITY SW IS
  PORT (
 	I	: in std_logic_vector(7 downto 0);
 	E 	: in std_logic;
 	O	: out std_logic_vector(7 downto 0)
    );
END SW;

ARCHITECTURE TypeArchitecture OF SW IS
BEGIN
    O <= I WHEN E = '1' ELSE (OTHERS => '0');
END TypeArchitecture;
