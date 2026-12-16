

DELETE FROM Person
WHERE id IN (
    SELECT id
    FROM (
        SELECT id,
               ROW_NUMBER() OVER (
                   PARTITION BY email
                   ORDER BY id ASC
               ) AS ran
        FROM Person
    ) AS a
    WHERE ran > 1
);