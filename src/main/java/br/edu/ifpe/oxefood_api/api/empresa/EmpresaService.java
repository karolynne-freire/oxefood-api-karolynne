package br.edu.ifpe.oxefood_api.api.empresa;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import br.edu.ifpe.oxefood_api.api.produto.Produto;
import br.edu.ifpe.oxefood_api.util.Util;
import jakarta.transaction.Transactional;

@Service
public class EmpresaService {

    private final EmpresaRepository repository;

    public EmpresaService(EmpresaRepository repository) {
        this.repository = repository;
    }

    public Empresa build(EmpresaDTO dto) {
        Empresa empresa = new Empresa();

        if (dto.getId() != null) {
            empresa = repository.findById(dto.getId()).orElse(new Empresa());
        }

        empresa.setSite(dto.getSite());
        empresa.setCnpj(dto.getCnpj());
        empresa.setInscricaoEstadual(dto.getInscricaoEstadual());
        empresa.setNomeEmpresarial(dto.getNomeEmpresarial());
        empresa.setNomeFantasia(dto.getNomeFantasia());
        empresa.setFone(dto.getFone());
        empresa.setFoneAlternativo(dto.getFoneAlternativo());

        return empresa;
    }

    @Transactional
    public Empresa cadastrar(EmpresaDTO dto) {
        Empresa empresa = build(dto);
        empresa.setHabilitado(true);
        return repository.save(empresa);
    }

    public List<Empresa> listar() {
        return repository.findAll();
    }

    public Empresa buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public Empresa atualizar(EmpresaDTO dto) {
        Empresa empresa = build(dto);
        return repository.save(empresa);
    }

    @Transactional
    public void remover(Long id) {
        Empresa empresa = repository.findById(id).orElseThrow();
        empresa.setHabilitado(false);
        repository.save(empresa);
    }

    @Transactional
public Empresa saveImage(Long id, MultipartFile imagem) {

Empresa empresa = buscarPorId(id);

String imagemUpada = Util.fazerUploadImagem(imagem);

if (imagemUpada != null) {
empresa.setImagem(imagemUpada);
}

return repository.save(empresa);
}

}