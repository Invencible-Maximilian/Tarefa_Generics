import java.util.ArrayList;
    public class Caixa<T> {

        private ArrayList<T> itens = new ArrayList<>();

        public void adicionar(T item) {
            itens.add(item);
        }

        public T pegar(int index) {
            return itens.get(index);
        }

        public int tamanho() {
            return itens.size();
        }

        public ArrayList<T> getItens() {
            return itens;
        }
    }
