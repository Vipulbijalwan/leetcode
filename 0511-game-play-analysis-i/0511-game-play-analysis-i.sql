# Write your MySQL query statement below
select player_id,event_date as first_login
from
(select *,
        Row_number() over(partition by player_id order by event_date asc) as run
        from Activity) as s
        where run =1;