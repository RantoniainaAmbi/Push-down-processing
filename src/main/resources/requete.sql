-- Q1
SELECT
    i.id,
    i.customer_name,
    SUM(il.quantity * il.unit_price) AS total
FROM invoice i
         JOIN invoice_line il ON il.invoice_id = i.id
GROUP BY i.id, i.customer_name
ORDER BY i.id;

-- Q2
SELECT
    i.id,
    i.customer_name,
    i.status,
    SUM(il.quantity * il.unit_price) AS total
FROM invoice i
         JOIN invoice_line il ON il.invoice_id = i.id
WHERE i.status IN ('CONFIRMED', 'PAID')
GROUP BY i.id, i.customer_name, i.status
ORDER BY i.id;

-- Q3
SELECT
    SUM(CASE WHEN i.status = 'PAID'
                 THEN il.quantity * il.unit_price ELSE 0 END) AS total_paid,

    SUM(CASE WHEN i.status = 'CONFIRMED'
                 THEN il.quantity * il.unit_price ELSE 0 END) AS total_confirmed,

    SUM(CASE WHEN i.status = 'DRAFT'
                 THEN il.quantity * il.unit_price ELSE 0 END) AS total_draft
FROM invoice i
         JOIN invoice_line il ON il.invoice_id = i.id;

--Q4
SELECT SUM(
               CASE
                   WHEN i.status = 'PAID' THEN il.quantity * il.unit_price
                   WHEN i.status = 'CONFIRMED' THEN il.quantity * il.unit_price * 0.5
                   ELSE 0
                   END
       ) AS weighted_turnover
FROM invoice i
         JOIN invoice_line il ON il.invoice_id = i.id;

--Q5-a
SELECT
    i.id,
    ROUND(SUM(il.quantity * il.unit_price), 2) AS total_ht,
    ROUND(SUM(il.quantity * il.unit_price) * (t.rate / 100), 2) AS total_tva,
    ROUND(SUM(il.quantity * il.unit_price) * (1 + t.rate / 100), 2) AS total_ttc
FROM invoice i
         JOIN invoice_line il ON il.invoice_id = i.id
         CROSS JOIN tax_config t
GROUP BY i.id, t.rate
ORDER BY i.id;


-- Q5-b
SELECT ROUND(SUM(
               CASE
                   WHEN i.status = 'PAID'
                       THEN (il.quantity * il.unit_price) * (1 + t.rate / 100)

                   WHEN i.status = 'CONFIRMED'
                       THEN (il.quantity * il.unit_price) * (1 + t.rate / 100) * 0.5

                   ELSE 0
                   END
       ),2) AS weighted_turnover_ttc
FROM invoice i
JOIN invoice_line il ON il.invoice_id = i.id
CROSS JOIN tax_config t;
