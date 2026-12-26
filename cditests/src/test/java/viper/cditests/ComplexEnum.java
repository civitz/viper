package viper.cditests;

import java.util.function.Predicate;
import javax.enterprise.context.ApplicationScoped;
import viper.CdiConfiguration;

@CdiConfiguration.PassAnnotations(ApplicationScoped.class)
@CdiConfiguration(producersForPrimitives = true, annotationName = "MyConfig", configurationBeanName = "*ConfInjector")
public enum ComplexEnum {
  NAME(s -> s != null && !s.isEmpty()),
  AGE(ComplexEnum::isInteger);

  Predicate<String> validator;

  private ComplexEnum(Predicate<String> validator) {
    this.validator = validator;
  }

  private static boolean isInteger(String value) {
    if (value == null) {
      return false;
    }
    try {
      Integer.parseInt(value);
      return true;
    } catch (NumberFormatException e) {
      return false;
    }
  }

  @CdiConfiguration.ConfigValidator
  Predicate<String> getValidator() {
    return validator;
  }
}
