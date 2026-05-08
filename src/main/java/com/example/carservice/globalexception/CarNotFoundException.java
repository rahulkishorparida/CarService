package com.example.carservice.globalexception;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;

public class CarNotFoundException extends RuntimeException {


    public CarNotFoundException(String message) {
        super(message);
    }
}
    // public CarNotFoundException(String message, Throwable cause) {
    //     super(message, cause);
    // }
    // } catch (DataAccessException ex) {

    // throw new CarNotFoundException(
    //         "Database error while updating car with id: " + id,
    //         ex
    // );
    //--------------------------------------
//  } catch (DataIntegrityViolationException ex) {
//     throw new DuplicateEmailException("Email already exists");
// }


