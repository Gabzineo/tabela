import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME) // disponível em tempo de execução
public @interface Tabela {
    String value();
}
