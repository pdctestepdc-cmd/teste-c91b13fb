import { Hero, ResourceOverview, PageBreadcrumb } from "../components";
import { alunosService } from "../services/alunos.service";
import { professorsService } from "../services/professors.service";
import { cursosService } from "../services/cursos.service";
import { aulasService } from "../services/aulas.service";
import { matriculasService } from "../services/matriculas.service";

export default function DashboardPage() {

  return (
    <div className="page">

      <PageBreadcrumb items={[{ label: `Painel de Gestão de Cursos de Línguas` }]} />

      <Hero title={`Bem-vindo ao Gerenciador de Cursos de Línguas!`} subtitle={`Administre facilmente alunos, professores, cursos, aulas e matrículas.`} />
      <ResourceOverview resources={[{ label: "Alunos", to: "/alunos", load: alunosService.list }, { label: "Professores", to: "/professors", load: professorsService.list }, { label: "Cursos", to: "/cursos", load: cursosService.list }, { label: "Aulas", to: "/aulas", load: aulasService.list }, { label: "Matrículas", to: "/matriculas", load: matriculasService.list }]} />
    </div>
  );
}
