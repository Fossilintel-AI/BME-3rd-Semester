CREATE TRIGGER trigger_UpdatePasswordExpiry
ON [Customer]
AFTER INSERT, UPDATE
AS
BEGIN
    DECLARE @ExpiryDate DATETIME;
    SET @ExpiryDate = DATEADD(YEAR, 1, GETDATE());

   
    IF EXISTS (SELECT 1 FROM inserted WHERE NOT EXISTS (SELECT 1 FROM deleted))  
    BEGIN
        UPDATE [Customer]
        SET PasswordExpiry = @ExpiryDate
        WHERE ID IN (SELECT ID FROM inserted);
    END

    
    IF EXISTS (SELECT 1 FROM inserted INNER JOIN deleted ON inserted.ID = deleted.ID)  
    BEGIN
        UPDATE c
        SET c.PasswordExpiry = @ExpiryDate
        FROM [Customer] c
        INNER JOIN inserted i ON c.ID = i.ID
        INNER JOIN deleted d ON d.ID = i.ID
        WHERE i.Password <> d.Password  
        AND i.Password IS NOT NULL;  
    END
END;
