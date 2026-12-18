# Write your MySQL query statement below
select s.customer_number
from Orders s
group by s.customer_number
order by count(*) desc
limit 1;