import { DataTable, ApiForm, PageBreadcrumb } from "../components";
import { Plus, X } from "lucide-react";
import { useState } from "react";
import { createPortal } from "react-dom";
import { aulasService } from "../services/aulas.service";
import { cursosService } from "../services/cursos.service";
import { professorsService } from "../services/professors.service";

export default function AulasPage() {
  const [createOpen, setCreateOpen] = useState(false);
  const [reloadToken, setReloadToken] = useState(0);
  const closeCreateDialog = () => setCreateOpen(false);


  return (
    <div className="page">

      <PageBreadcrumb items={[{ label: `Listagem de Aulas` }]} />

      <header className="page-header">
        <div>
          <h1 className="page-title">{`Listagem de Aulas`}</h1>
        </div>
      </header>
      <p style={{ margin: "-18px 0 20px 0" }}>{`Gerencie aulas cadastrados, revise status e execute ações recorrentes.`}</p>
      <div className="page-actions">
        <button className="btn btn-primary" type="button" onClick={() => setCreateOpen(true)}>
          <Plus size={16} aria-hidden="true" />
          Adicionar
        </button>
      </div>
      <DataTable load={aulasService.list} reloadToken={reloadToken} columns={[{"key":"data","label":"Data"},{"key":"horario","label":"Horário"},{"key":"topico","label":"Tópico"},{"key":"cursoId","label":"Curso"},{"key":"professorId","label":"Professor"}]} idKey={"id"} fields={[{"name":"data","label":"Data","type":"date","required":true,"readOnly":false},{"name":"horario","label":"Horário","type":"text","required":true,"readOnly":false,"placeholder":"HH:mm"},{"name":"topico","label":"Tópico","type":"text","required":true,"readOnly":false},{"name":"cursoId","label":"Curso","type":"number","required":true,"readOnly":false,"relation":{"endpoint":"/api/cursos","valueKey":"id"}},{"name":"professorId","label":"Professor","type":"number","required":true,"readOnly":false,"relation":{"endpoint":"/api/professors","valueKey":"id"}}]} relationLoaders={{ "cursoId": cursosService.list, "professorId": professorsService.list }} onUpdate={aulasService.update} onDelete={aulasService.remove} />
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
              submit={aulasService.create}
              fields={[{"name":"data","label":"Data","type":"date","required":true,"readOnly":false},{"name":"horario","label":"Horário","type":"text","required":true,"readOnly":false,"placeholder":"HH:mm"},{"name":"topico","label":"Tópico","type":"text","required":true,"readOnly":false},{"name":"cursoId","label":"Curso","type":"number","required":true,"readOnly":false,"relation":{"endpoint":"/api/cursos","valueKey":"id"}},{"name":"professorId","label":"Professor","type":"number","required":true,"readOnly":false,"relation":{"endpoint":"/api/professors","valueKey":"id"}}]}
              submitLabel="Adicionar"
              relationLoaders={{ "cursoId": cursosService.list, "professorId": professorsService.list }}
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
