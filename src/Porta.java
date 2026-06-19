import java.util.Random;

public class Porta {
	
	static final int TAMANHO = 10000;
	static int[] tam = new int[TAMANHO];
	
	static int posicaoInicial = TAMANHO/2;
	

	public static void main(String[] args) {
		 // inicializa o vetor de 10.000 posições
	    muro();

	    System.out.println("=================================");
	    System.out.println("BUSCA DA PORTA NO MURO INFINITO");
	    System.out.println("=================================");
	    System.out.println("Posição inicial: " + posicaoInicial);

	    System.out.println("\nExecutando algoritmo O(n²):");
	    algoritmoQuadratico();

	    System.out.println("\n-----------------------------");

	    System.out.println("\nExecutando algoritmo O(n):");
	    algoritmoLinear();

	    System.out.println("\nFim da execução.");
	}
	
	//cria o muro e coloca a porta aleatoriamente
	static void muro() {
		Random random = new Random();
		for(int i = 0;i < TAMANHO;i++) {
			tam[i] = 0;
		}
		int porta = random.nextInt(TAMANHO);
		tam[porta] = 1;
		System.out.println("Porta criada na posição: " + porta);
	}
	
	 // verifica se existe porta
	static boolean examinar(int posicao) {
		if(posicao < 0|| posicao >= TAMANHO) {
			return false;
		}
		return tam[posicao] == 1;
	}
	
	//cria algoritmo linear
	static void algoritmoLinear() {

	    // posição atual do personagem
	    // começa no ponto inicial do muro
	    int posicao = posicaoInicial;

	    // contador de passos realizados
	    int passos = 0;

	    // distância máxima que será percorrida
	    // começa com 1 passo
	    int alcance = 1;

	    // direção do movimento
	    // 1 = direita
	    // -1 = esquerda
	    int direcao = 1;

	    // laço infinito até encontrar a porta
	    while (true) {

	        // percorre o alcance atual
	        // examinando posição por posição
	        for (int i = 0; i < alcance; i++) {

	            // move um passo na direção atual
	            posicao += direcao;

	            // conta o passo realizado
	            passos++;

	            // impede sair do limite esquerdo do vetor
	            if (posicao < 0) {
	                posicao = 0;
	            }

	            // impede sair do limite direito do vetor
	            if (posicao >= TAMANHO) {
	                posicao = TAMANHO - 1;
	            }

	            // verifica se existe porta
	            // na posição atual
	            if (examinar(posicao)) {

	                System.out.println(
	                    "Porta encontrada na posição: "
	                    + posicao
	                );

	                System.out.println(
	                    "Quantidade de passos: "
	                    + passos
	                );

	                // encerra o método
	                return;
	            }
	        }

	        // dobra a distância percorrida
	        
	        alcance *= 2;

	        // troca a direção da busca
	       
	        direcao *= -1;
	    }
	}
	//cria algoritmo quadratico
	static void algoritmoQuadratico() {

	    // variável que representa a posição atual
	    int posicao;

	    // contador de passos realizados
	    int passos = 0;

	    // distância da busca
	    // começa procurando 1 passo longe
	    int distancia = 1;

	    // laço infinito até encontrar a porta
	    while (true) {

	        // ==========================
	        // BUSCA PARA A DIREITA
	        // ==========================

	        // volta para posição inicial
	        posicao = posicaoInicial;

	        // anda "distancia" passos
	        for (int i = 0; i < distancia; i++) {

	            // move um passo para direita
	            posicao++;

	            // contabiliza passo
	            passos++;

	            // verifica se encontrou a porta
	            if (examinar(posicao)) {

	                System.out.println(
	                    "Porta encontrada na posição: "
	                    + posicao
	                );

	                System.out.println(
	                    "Quantidade de passos: "
	                    + passos
	                );

	                // encerra o método
	                return;
	            }
	        }

	        // simula o retorno ao ponto inicial
	        // custo de voltar = distancia passos
	        passos += distancia;

	        // ==========================
	        // BUSCA PARA A ESQUERDA
	        // ==========================

	        // retorna ao ponto inicial
	        posicao = posicaoInicial;

	        // anda "distancia" passos
	        for (int i = 0; i < distancia; i++) {

	            // move um passo para esquerda
	            posicao--;

	            // contabiliza passo
	            passos++;

	            // verifica se encontrou a porta
	            if (examinar(posicao)) {

	                System.out.println(
	                    "Porta encontrada na posição: "
	                    + posicao
	                );

	                System.out.println(
	                    "Quantidade de passos: "
	                    + passos
	                );

	                // encerra execução
	                return;
	            }
	        }

	        // simula volta ao início
	        passos += distancia;

	        // aumenta a distância da busca
	        
	        distancia++;
	    }
	}
}
