set echo off
set verify off
alter session set NLS_DATE_FORMAT='YYYY-MM-DD';
set serveroutput on
set feedback off

prompt <tasks>

prompt <task n="1.1">
prompt <![CDATA[

prompt ]]>
prompt </task>

prompt <task n="2.1">
prompt <![CDATA[

prompt ]]>
prompt </task>

prompt <task n="3.1">
prompt <![CDATA[
INSERT INTO customer VALUES (200016, 'Simphiwe Mankge', 'Cebile Mkhatshwa', 'Shongwe', DATE '1999-10-29', 'Budapest', 'Kunigunda utja 25', '10111', DATE '2018-11-18', DATE '2029-11-19');
prompt ]]>
prompt </task>

prompt <task n="3.2">
prompt <![CDATA[
UPDATE car
  SET color = 'yellow' , airconditioner = 1
  where brand = 'Opel' and cartype = 'Astra' and licenseplate = 'GZD-321';
prompt ]]>
prompt </task>

prompt <task n="3.3">
prompt <![CDATA[
UPDATE car
SET rentable = 0
WHERE performance < 65 
  AND (EXTRACT(YEAR FROM CURRENT_DATE) - EXTRACT(YEAR FROM registration)) >= 4;
prompt ]]>
prompt </task>

prompt <task n="3.4">
prompt <![CDATA[
update rental r
set r.deadline = TRUNC(r.deadline) + 2
where r.customerid IN(
select c.customerid from customer c
where c.residence = 'Budapest');
prompt ]]>
prompt </task>

prompt <task n="3.5">
prompt <![CDATA[
DELETE FROM Car
WHERE CARID IN (
    SELECT c.CARID
    FROM Car c
    LEFT JOIN Rental r ON c.CARID = r.CARID
    WHERE c.RENTABLE = 0
      AND r.RENTALID IS NULL
      AND EXTRACT(YEAR FROM SYSDATE) - EXTRACT(YEAR FROM c.REGISTRATION) > 8);
prompt ]]>
prompt </task>

prompt <task n="3.6">
prompt <![CDATA[
INSERT INTO rental 
  (RENTALID, CARID, CUSTOMERID, PICKUPDATE, DEADLINE, DROPOFFDATE, PICKUPKM, DROPOFFKM, PRICE, PAID, PAYMENTMETHOD) 
VALUES 
  (300032, 
   (SELECT CARID FROM car WHERE licenseplate = 'DDR-007'), 
   (SELECT CUSTOMERID FROM customer WHERE name = 'Simphiwe Mankge'), 
   DATE '2024-11-20', 
   DATE '2024-11-29', 
   DATE '2024-11-29', 
   10000, 
   12000, 
   2560, 
   1, 
   'T');
prompt ]]>
prompt </task>
prompt </tasks>