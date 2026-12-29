package qsa.application;


//RELIES ON STORED PROC
//DELIMITER $$
//
//CREATE PROCEDURE generateUniquePasscodeForTest(IN test_id INT, OUT generated_code VARCHAR(7))
//BEGIN
//    DECLARE code INT;
//    DECLARE code_exists INT;
//
//    -- Try generating a unique code
//    REPEAT
//        -- Generate a 7-digit random number (between 1000000 and 9999999)
//        SET code = FLOOR(RAND() * 9000000) + 1000000;
//        
//        -- Debug: Show the generated code
//        SELECT code AS generated_code_attempt;
//
//        -- Check if the generated code already exists in the database
//        SELECT COUNT(*) INTO code_exists 
//        FROM tests 
//        WHERE passcode = code;
//        
//        -- Debug: Show whether the code already exists
//        SELECT code_exists AS code_exists_status;
//
//    UNTIL code_exists = 0 END REPEAT;
//
//    -- Set the output parameter to the generated code
//    SET generated_code = CAST(code AS CHAR);
//    
//    -- Debug: Show the final generated code
//    SELECT generated_code AS final_generated_code;
//
//    -- Update the specified test row with the generated passcode
//    UPDATE tests 
//    SET passcode = generated_code 
//    WHERE id = test_id;
//END $$
//
//DELIMITER ;
