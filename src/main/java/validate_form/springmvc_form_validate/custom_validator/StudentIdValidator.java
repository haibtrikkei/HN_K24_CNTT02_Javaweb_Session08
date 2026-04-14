package validate_form.springmvc_form_validate.custom_validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

@Component
public class StudentIdValidator implements ConstraintValidator<StuIdValid, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value==null || value.length()==0){
            return true;
        }
        try{
            Long data = Long.parseLong(value);
            if(data<=0){
                return false;
            }
            return true;
        }catch(Exception e){
            return false;
        }
    }
}
