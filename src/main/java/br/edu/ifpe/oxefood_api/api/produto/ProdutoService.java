package br.edu.ifpe.oxefood_api.api.produto;
import java.util.List;
import org.springframework.stereotype.Service;
import br.edu.ifpe.oxefood_api.api.empresa.EmpresaRepository;
import jakarta.transaction.Transactional;
//import br.edu.ifpe.oxefood_api.exception.ProdutoException;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;
    private final EmpresaRepository empresaRepository;

    public ProdutoService(ProdutoRepository repository, EmpresaRepository empresaRepository) {
        this.repository = repository;
        this.empresaRepository = empresaRepository;
    }

    public Produto build(ProdutoDTO dto) {
        Produto produto = new Produto();

        if (dto.getId() != null) {
            produto = repository.findById(dto.getId()).orElse(new Produto());
        }

        if (dto.getIdEmpresa() != null) {
            produto.setEmpresa(empresaRepository.findById(dto.getIdEmpresa()).orElse(null));
        }

        produto.setCodigo(dto.getCodigo());
        produto.setTitulo(dto.getTitulo());
        produto.setDescricao(dto.getDescricao());
        produto.setValorUnitario(dto.getValorUnitario());
        produto.setTempoEntregaMinimo(dto.getTempoEntregaMinimo());
        produto.setTempoEntregaMaximo(dto.getTempoEntregaMaximo());

        return produto;
    }

    @Transactional
    public Produto cadastrar(ProdutoDTO dto) {
        Produto produto = build(dto);
        produto.setHabilitado(true);
        return repository.save(produto);
    }

    public List<Produto> listar() {
        return repository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public Produto atualizar(ProdutoDTO dto) {
        Produto produto = build(dto);
        return repository.save(produto);
    }

    @Transactional
    public void remover(Long id) {
        Produto produto = repository.findById(id).orElseThrow();
        produto.setHabilitado(false);
        repository.save(produto);
    }


    //   @Transactional
//public Produto cadastrar(ProdutoDTO dto) {

//Produto produto = build(dto);

    //   	if (produto.getValorUnitario() < 10) {
    //    		throw new ProdutoException(ProdutoException.MSG_VALOR_MINIMO_PRODUTO);
      // 	}

      // 	produto.setHabilitado(true);
      // 	return repository.save(produto);
//}    
public List<Produto> filtrar(String codigo, String titulo, Long idCategoria) {

       List<Produto> listaProdutos = repository.findAll();

       if ((codigo != null && !"".equals(codigo)) &&
           (titulo == null || "".equals(titulo)) &&
           (idCategoria == null)) {
               listaProdutos = repository.consultarPorCodigo(codigo);
       } else if (
           (codigo == null || "".equals(codigo)) &&
           (titulo != null && !"".equals(titulo)) &&
           (idCategoria == null)) {    
               listaProdutos = repository.findByTituloContainingIgnoreCaseOrderByTituloAsc(titulo);
       } else if (
           (codigo == null || "".equals(codigo)) &&
           (titulo == null || "".equals(titulo)) &&
           (idCategoria != null)) {
               listaProdutos = repository.consultarPorCategoria(idCategoria); 
       } else if (
           (codigo == null || "".equals(codigo)) &&
           (titulo != null && !"".equals(titulo)) &&
           (idCategoria != null)) {
               listaProdutos = repository.consultarPorTituloECategoria(titulo, idCategoria); 
       }

       return listaProdutos;
}


}