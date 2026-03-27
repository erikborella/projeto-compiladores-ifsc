package ifsc.compiladores.projeto.LLVM.translator.definitions.types;

import ifsc.compiladores.projeto.LLVM.translator.Fragment;

import java.util.ArrayList;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class StructDefinition implements Fragment {
    private final String name;
    private final ArrayList<StructField> fields;

    public StructDefinition(String name, ArrayList<StructField> fields) {
        this.name = name;
        this.fields = fields;
    }

    public String getName() {
        return name;
    }

    public ArrayList<StructField> getFields() {
        return fields;
    }
    
    public OptionalInt getFieldIndex(String fieldName) {
        for (int i = 0; i < this.fields.size(); i++) {
            if (this.fields.get(i).name().equals(fieldName)) {
                return OptionalInt.of(i);
            }
        }
        
        return OptionalInt.empty();
    }

    public StructField getField(String fieldName) {
        return this.fields.stream()
                .filter(field -> field.name().equals(fieldName))
                .findFirst()
                .orElse(null);
    }

    @Override
    public String getText() {
        String fieldsDefinition = this.fields.stream()
                .map(field -> field.type().getText())
                .collect(Collectors.joining(", "));

        return String.format("%%struct.%s = type { %s }", this.name, fieldsDefinition);
    }
}
