package ifsc.compiladores.projeto.LLVM;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LLVMCompilerStructTest {

    @Test
    void shouldCompileStructDeclarationAndNestedFieldAccess() {
        String sourceCode = """
                struct Sub {
                    int inteiro;
                };
                                
                struct Principal {
                    int numero;
                    struct Sub sub;
                };
                                
                main() {
                    struct Principal s;
                    int inteiro;
                    s.sub.inteiro = 10;
                    inteiro = s.sub.inteiro;
                }
                """;

        String ir = LLVMCompiler.compileToIR(sourceCode);

        assertTrue(ir.contains("%struct.Sub = type { i32 }"));
        assertTrue(ir.contains("%struct.Principal = type { i32, %struct.Sub }"));
        assertTrue(ir.contains("getelementptr inbounds %struct.Principal"));
        assertTrue(ir.contains("getelementptr inbounds %struct.Sub"));
    }
}
