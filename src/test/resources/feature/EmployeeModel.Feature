Feature: create Employee models in Ninzahrm

  Background:
    Given Base URI is set for Employee Models

  Scenario Outline: Create employee with different data
    When I send POST request to "/employees" using "<designation>" "<dob>" "<email>" "<empName>" "<experience>" "<mobileNo>" "<project>" "<role>" "<username>"
    Then employee POST response statuscode should be 201
    And validate created employee response

    When I send GET ALL EMPLOYEE request to "/employees"
    Then employee GET response statuscode should be 200
    And validate employee exists in get all response

    When I send Employee PATCH request to "/employee/{empId}" to update experience to 10
    Then employee response status should be 200

    When I send Employee DELETE request to "/employee/{empId}"
    Then employee response status should be 500

    Examples:
      | designation | dob        | email                   | empName        | experience | mobileNo   | project           | role    | username     |
      | Developer   | 12/05/1998 | lokesh031@gmail.com     | Lokesh1 S      | 3          | 9876543210 | HRMS Portal       | Admin   | Lokes6h56858 |
      | Tester      | 22/08/1997 | arun032@gmail.com       | Arun Balaji2   | 2          | 9123456780 | Payroll System    | User    | Arun801      |
      | Manager     | 30/11/1995 | rahul303@gmail.com      | Rahul Sharma3  | 8          | 9988776655 | Employee Tracker  | Manager | Rahul903     |
      | Analyst     | 15/03/1999 | kish034@gmail.com       | Kishore4 Rs    | 1          | 9090909090 | Leave Management  | User    | Kishore905   |
      | Architect   | 10/07/1996 | chotabheem035@gmail.com | Madhan5 G      | 6          | 9999999999 | Recruitment Suite | Admin   | Madhan009    |