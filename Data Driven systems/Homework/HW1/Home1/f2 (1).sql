CREATE PROCEDURE cancel_invoice
    @name NVARCHAR(100),  
    @orderId INT          
AS
BEGIN
    
    DECLARE @productId INT;
    DECLARE @quantity INT;
    DECLARE @invoiceId INT;

   
    SELECT @invoiceId = i.ID
    FROM Invoice i
    INNER JOIN [Order] o ON o.ID = i.OrderID
    INNER JOIN Customer c ON c.ID = o.CustomerSiteID  
    WHERE c.Name = @name AND i.OrderID = @orderId AND i.Cancelled = 0;

    
    IF @invoiceId IS NULL
    BEGIN
        THROW 51000, 'No valid invoice found for the provided customer name and order ID.', 1;
        RETURN;
    END

   
    DECLARE itemCursor CURSOR FOR
    SELECT oi.ProductID, oi.Amount
    FROM OrderItem oi
    INNER JOIN InvoiceItem ii ON ii.OrderItemID = oi.ID
    WHERE ii.InvoiceID = @invoiceId;

    OPEN itemCursor;

   
    FETCH NEXT FROM itemCursor INTO @productId, @quantity;

   
    WHILE @@FETCH_STATUS = 0
    BEGIN
      
        UPDATE Product
        SET Stock = Stock + @quantity
        WHERE ID = @productId;

     
        FETCH NEXT FROM itemCursor INTO @productId, @quantity;
    END;

   
    CLOSE itemCursor;
    DEALLOCATE itemCursor;

   
    UPDATE Invoice
    SET Cancelled = 1
    WHERE ID = @invoiceId;
END;
