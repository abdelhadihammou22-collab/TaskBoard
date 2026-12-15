package fr.univrouen.taskboard.validator;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;
import java.time.LocalDate;

@FacesValidator("futureOrPresentDateValidator")
public class FutureOrPresentDateValidator implements Validator<LocalDate> {

    // Vérifie que la date est vide ou supérieure ou égale à aujourd'hui.
    @Override
    public void validate(FacesContext context, UIComponent component, LocalDate value) throws ValidatorException {
        if (value != null && value.isBefore(LocalDate.now())) {
            if (component instanceof UIInput input) {
                input.setValid(false);
            }
            FacesMessage message = new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "La date d'échéance ne peut pas être déjà passée.",
                    null
            );
            throw new ValidatorException(message);
        }
    }
}