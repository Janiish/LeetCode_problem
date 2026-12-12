# Write your MySQL query statement below
select tweet_id
from tweets 
where LENgth(content)>15;