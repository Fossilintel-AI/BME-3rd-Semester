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
select * from car;
prompt ]]>
prompt </task>

prompt <task n="2.2">
prompt <![CDATA[
select brand,licenseplate from car;
prompt ]]>
prompt </task>

prompt <task n="2.3">
prompt <![CDATA[
SELECT car.licenseplate,car.brand,car.cartype,rental.pickupdate,rental.dropoffdate FROM car,rental 
WHERE car.carid = rental.carid AND car.registration < Date'2010-01-01' 
ORDER BY 
    car.licenseplate ASC, 
    car.brand DESC;
prompt ]]>
prompt </task>

prompt <task n="2.4">
prompt <![CDATA[
SELECT car.licenseplate,car.vehicleidnum,car.color,rental.pickupdate from car, rental
where Car.carid = Rental.carid AND car.color = 'white' AND rental.dropoffdate is Null
order by rental.pickupdate DESC,car.licenseplate ASC;
prompt ]]>
prompt </task>

prompt <task n="2.5">
prompt <![CDATA[
SELECT rental.RentalId, car.LicensePlate, rental.PickUpKm, rental.DropOffKm, rental.PickUpDate, rental.DropOffDate from car
Left Join rental on car.carid =rental.carid
order by car.licenseplate ASC,rental.pickupdate DESC;
prompt ]]>
prompt </task>

prompt <task n="2.6">
prompt <![CDATA[
SELECT car.rentable AS Rentable, 
       CAST(AVG(CURRENT_DATE -car.registration) AS INTEGER) AS Age
FROM car
GROUP BY car.rentable;
prompt ]]>
prompt </task>

prompt <task n="2.7">
prompt <![CDATA[
SELECT car.LicensePlate, car.VehicleIdNum, car.Brand, car.CarType, car.Registration, car.Performance FROM car 
JOIN rental ON car.carid = rental.carid 
GROUP BY car.LicensePlate, car.VehicleIdNum, car.Brand, car.CarType, car.Registration, car.Performance 
HAVING COUNT(rental.carid) = 3;
prompt ]]>
prompt </task>

prompt <task n="2.8">
prompt <![CDATA[
select car.Brand, car.CarType, car.Registration,car.Performance from car
Left JOIN rental on car.carid = rental.carid 
where rental.carid is null  
order by car.performance DESC;
prompt ]]>
prompt </task>

prompt <task n="3.1">
prompt <![CDATA[

prompt ]]>
prompt </task>
prompt </tasks>