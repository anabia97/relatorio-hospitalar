Public class Main { 
    public static void main(String[] args) {
    
    RelatorioHospitalar relatorio = new RelatorioHospitalar();

    relatorio.cadastrar(
        "Lillian Silva",
        35,
        "Dr. Thiago",
        "gripe" ,
        "26/05/2026"
    );

    System.out.println("Relatório Original:");
    Relaorio.exibir();

    Relatorio.Editar("Gripe em recuperação");

    System.out.println("\nRelatório Atualizado:");
    Relatorio.exibir();



    }
 }