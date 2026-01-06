import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

public class Teste {
    @Tabela(value = "nomeTabela")
    String nome;

    static void main() {
        Teste teste = new Teste();
        Annotation[] annotations = teste.getClass().getAnnotations();

        for (Field atributo : teste.getClass().getDeclaredFields()) {
            if(atributo.isAnnotationPresent(Tabela.class)) {
                Tabela t = atributo.getAnnotation(Tabela.class);
                System.out.printf("Nome da anotação: %s \n", t.toString());
                System.out.printf("Valor da anotação: %s \n", t.value());
            }
        }
    }

}
