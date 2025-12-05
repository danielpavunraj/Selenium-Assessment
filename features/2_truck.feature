@truck
Feature: Truck Page

Background: User is in Truck page

Scenario Outline: user enter valid truck vehicle data
When user select valid make "<make>"and enter valid engineperformance "<engine>"
And  enter valid Date of manufactor "<date>" and select valid no of seat "<seat>"
And enter valid payload "<payload>" and enter valid total weight "<weight>"
And select valid fuel type "<fuel>" and enter valid list price "<price>" 
And enter valid licence plate number "<licence>" and enter valid annual mileage "<mileage>"
And click valid data click next button
Then System navigate to next insurance data page in truck page

Examples: 
	|	make |	engine | date | seat  |	payload	|	weight | fuel | price | licence | mileage |
	|	2	|	104	| 02/12/2003| 2 |100	|1000	| 1 | 12500 | TN471234 | 12000 |
	
Scenario Outline: user enter invalid vehicle data
When user select invalid make "<make>"and enter invalid engineperformance "<engine>"
And  enter invalid Date of manufactor "<date>" and select invalid no of seat "<seat>"
And enter invalid payload "<payload>" and enter invalid total weight "<weight>"
And select invalid fuel type "<fuel>" and enter invalid list price "<price>" 
And enter invalid licence plate number "<licence>" and enter invalid annual mileage "<mileage>"
And click invalid data click next button
Then System display error message in truck page

Examples: 
	|	make |	engine | date | seat |	payload	|	weight	| fuel | price | licence | mileage |
	|	0	|	104222	| 02/12/2026| 0	|10	|10	| 0 | -500 |  !@1234 | -500 |