import java.util.*;

        public class Main {
            public static void main(String[] args) {
                Audi m8 = new Audi("m8",2024,"FPS0T11", "prata", "V8");
                Honda corollaCross = new Honda("Corolla Cross",2023,"STB7P90","preto",true);
                Caixa box = new Caixa();

                box.adicionar(corollaCross);
                box.adicionar(m8);

                ArrayList<Object> carros = box.getItens();
                for (int i = 0; i < carros.size(); i++) {
                    Object carro = carros.get(i);

                    System.out.println(carro.toString());
                }
        }
    }
