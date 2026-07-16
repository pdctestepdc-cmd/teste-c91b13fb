import { DataTable, ApiForm, PageBreadcrumb } from "../components";
import { Plus, X } from "lucide-react";
import { useState } from "react";
import { createPortal } from "react-dom";
import { matriculasService } from "../services/matriculas.service";
import { alunosService } from "../services/alunos.service";
import { cursosService } from "../services/cursos.service";

export default function MatriculasPage() {
  const [createOpen, setCreateOpen] = useState(false);
  const [reloadToken, setReloadToken] = useState(0);
  const closeCreateDialog = () => setCreateOpen(false);


  return (
    <div className="page">

      <PageBreadcrumb items={[{ label: `Listagem de Matriculas` }]} />

      <header className="page-header">
        <div>
          <h1 className="page-title">{`Listagem de Matriculas`}</h1>
        </div>
      </header>
      <p style={{ margin: "-18px 0 20px 0" }}>{`Gerencie matriculas cadastrados, revise status e execute ações recorrentes.`}</p>
      <div className="page-actions">
        <button className="btn btn-primary" type="button" onClick={() => setCreateOpen(true)}>
          <Plus size={16} aria-hidden="true" />
          Adicionar
        </button>
      </div>
      <DataTable load={matriculasService.list} reloadToken={reloadToken} columns={[{"key":"dataInscricao","label":"Data de Inscrição"},{"key":"status","label":"Status"},{"key":"alunoId","label":"Aluno"},{"key":"cursoId","label":"Curso"}]} idKey={"id"} fields={[{"name":"dataInscricao","label":"Data de Inscrição","type":"date","required":true,"readOnly":false},{"name":"status","label":"Status","type":"text","required":true,"readOnly":false},{"name":"alunoId","label":"Aluno","type":"number","required":true,"readOnly":false,"relation":{"endpoint":"/api/alunos","valueKey":"id"}},{"name":"cursoId","label":"Curso","type":"number","required":true,"readOnly":false,"relation":{"endpoint":"/api/cursos","valueKey":"id"}}]} relationLoaders={{ "alunoId": alunosService.list, "cursoId": cursosService.list }} onUpdate={matriculasService.update} onDelete={matriculasService.remove} />
      {createOpen && createPortal(
        <div className="dialog-overlay" role="presentation" onClick={closeCreateDialog}>
          <section
            className="dialog-content shadcn-dialog"
            role="dialog"
            aria-modal="true"
            aria-labelledby="create-dialog-title"
            onClick={(event) => event.stopPropagation()}
          >
            <header className="dialog-header">
              <div>
                <h2 id="create-dialog-title" className="dialog-title">Adicionar</h2>
                <p className="dialog-description">Preencha os dados para criar um novo registro.</p>
              </div>
              <button className="icon-btn" type="button" onClick={closeCreateDialog} aria-label="Fechar">
                <X size={16} aria-hidden="true" />
              </button>
            </header>
            <ApiForm
              submit={matriculasService.create}
              fields={[{"name":"dataInscricao","label":"Data de Inscrição","type":"date","required":true,"readOnly":false},{"name":"status","label":"Status","type":"text","required":true,"readOnly":false},{"name":"alunoId","label":"Aluno","type":"number","required":true,"readOnly":false,"relation":{"endpoint":"/api/alunos","valueKey":"id"}},{"name":"cursoId","label":"Curso","type":"number","required":true,"readOnly":false,"relation":{"endpoint":"/api/cursos","valueKey":"id"}}]}
              submitLabel="Adicionar"
              relationLoaders={{ "alunoId": alunosService.list, "cursoId": cursosService.list }}
              onSuccess={() => {
                setCreateOpen(false);
                setReloadToken((value) => value + 1);
              }}
            />
          </section>
        </div>,
        document.body
      )}
    </div>
  );
}
