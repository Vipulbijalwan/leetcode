-- SELECT *
-- FROM Users AS u
-- LEFT JOIN Orders AS o
--     ON u.user_id = o.buyer_id
-- LEFT JOIN Items AS i
--     ON o.item_id = i.item_id;
-- where 

with cte as (select buyer_id ,count(*) as total
from orders
WHERE YEAR(order_date) = 2019
group by buyer_id)

select user_id as buyer_id,join_date,coalesce(s.total,0) as orders_in_2019
from Users as u
left join cte as s
on u.user_id = s.buyer_id