/* Write your PL/SQL query statement below */
select d.name department, e.name employee, e.salary salary
from department d
inner join employee e on d.id=e.departmentId
where (departmentId, salary) in (
select departmentId, max(salary)
from employee
group by departmentId);