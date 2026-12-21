# Write your MySQL query statement below
with RankedEmployee as (
    select departmentId,name,salary,
    dense_rank() over (
        partition by departmentId
        order by salary desc
    ) as salary_rank
    from employee
)

select d.name as Department,r.name as Employee,r.salary as Salary
from RankedEmployee r
join Department d
on r.departmentId = d.id
where r.salary_rank<=3;