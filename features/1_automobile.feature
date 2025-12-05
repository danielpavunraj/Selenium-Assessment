@automobile
Feature: Automobile Page

Background: User is in automobile page

Scenario Outline: user enter valid vehicle data
When user select valid make "<make>"and enter valid engineperformance "<engine>"
And  enter valid Date of manufactor "<date>" and select valid no of seat "<seat>"
And select valid fuel type "<fuel>" and enter valid list price "<price>" 
And enter valid licence plate number "<licence>" and enter valid annual mileage "<mileage>"
And click valid data click next button
Then System navigate to next insurance data page

Examples: 
	|	make |	engine | date | seat | fuel | price | licence | mileage |
	|	2	|	104	| 02/12/2003| 2 | 1 | 12500 | TN471234 | 12000 |
	
Scenario Outline: user enter invalid vehicle data
When user select invalid make "<make>"and enter invalid engineperformance "<engine>"
And  enter invalid Date of manufactor "<date>" and select invalid no of seat "<seat>"
And select invalid fuel type "<fuel>" and enter invalid list price "<price>" 
And enter invalid licence plate number "<licence>" and enter invalid annual mileage "<mileage>"
And click invalid data click next button
Then System display error message

Examples: 
	|	make |	engine | date | seat | fuel | price | licence | mileage |
	|	0	|	104222	| 02/12/2026| 0 | 0 | -500 |  !@1234 | -500 |