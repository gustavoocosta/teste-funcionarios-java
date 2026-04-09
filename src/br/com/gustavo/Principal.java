import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class Principal {

    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final Locale LOCALE_BR = new Locale("pt", "BR");
    private static final NumberFormat FORMATADOR_NUMERO = NumberFormat.getNumberInstance(LOCALE_BR);

    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

        FORMATADOR_NUMERO.setMinimumFractionDigits(2);
        FORMATADOR_NUMERO.setMaximumFractionDigits(2);

        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloisa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        funcionarios.removeIf(funcionario -> funcionario.getNome().equals("João"));

        System.out.println("3.3 - LISTA DE FUNCIONÁRIOS:");
        imprimirFuncionarios(funcionarios);

        funcionarios.forEach(funcionario ->
            funcionario.setSalario(
                funcionario.getSalario().multiply(new BigDecimal("1.10")).setScale(2, RoundingMode.HALF_UP)
            )
        );

        System.out.println("\n3.4 - FUNCIONÁRIOS COM AUMENTO DE 10%:");
        imprimirFuncionarios(funcionarios);

        Map<String, List<Funcionario>> agrupadosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        System.out.println("\n3.6 - FUNCIONÁRIOS AGRUPADOS POR FUNÇÃO:");
        agrupadosPorFuncao.forEach((funcao, lista) -> {
            System.out.println("\nFunção: " + funcao);
            lista.forEach(Principal::imprimirFuncionario);
        });

        System.out.println("\n3.8 - ANIVERSARIANTES DOS MESES 10 E 12:");
        funcionarios.stream()
                .filter(f -> f.getDataNascimento().getMonthValue() == 10 || f.getDataNascimento().getMonthValue() == 12)
                .forEach(Principal::imprimirFuncionario);

        Funcionario maisVelho = funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .orElse(null);

        if (maisVelho != null) {
            int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
            System.out.println("\n3.9 - FUNCIONÁRIO COM MAIOR IDADE:");
            System.out.println("Nome: " + maisVelho.getNome() + " | Idade: " + idade);
        }

        System.out.println("\n3.10 - FUNCIONÁRIOS EM ORDEM ALFABÉTICA:");
        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(Principal::imprimirFuncionario);

        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("\n3.11 - TOTAL DOS SALÁRIOS:");
        System.out.println(FORMATADOR_NUMERO.format(totalSalarios));

        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        System.out.println("\n3.12 - QUANTOS SALÁRIOS MÍNIMOS GANHA CADA FUNCIONÁRIO:");
        funcionarios.forEach(funcionario -> {
            BigDecimal quantidadeSalarios = funcionario.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println(funcionario.getNome() + " = " + quantidadeSalarios + " salários mínimos");
        });
    }

    private static void imprimirFuncionarios(List<Funcionario> funcionarios) {
        funcionarios.forEach(Principal::imprimirFuncionario);
    }

    private static void imprimirFuncionario(Funcionario funcionario) {
        System.out.println(
                "Nome: " + funcionario.getNome()
                + " | Data Nascimento: " + funcionario.getDataNascimento().format(FORMATADOR_DATA)
                + " | Salário: " + FORMATADOR_NUMERO.format(funcionario.getSalario())
                + " | Função: " + funcionario.getFuncao()
        );
    }
}
