-- Platform: Coding Ninjas (Code360)
-- Problem: Tree Node (MCQ Problem)
-- URL: https://www.naukri.com/code360/problems/tree-node_2119334
-- Language: SQL
-- Difficulty: Unknown
-- Topics: in SQL
-- Runtime: N/A
-- Memory: N/A
-- Synced: 2026-12-30T12:31:08.377Z

SELECT
    t.id,
    CASE
        WHEN t.p_id IS NULL THEN 'Root'
        WHEN EXISTS (
            SELECT 1
            FROM tree c
            WHERE c.p_id = t.id
        ) THEN 'Inner'
        ELSE 'Leaf'
    END AS Type
FROM tree t
ORDER BY t.id;
