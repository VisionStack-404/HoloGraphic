# Write your MySQL query statement below
select m.id from Weather m join Weather n on datediff(m.recordDate,n.recordDate) = 1 where 
m.temperature > n.temperature;