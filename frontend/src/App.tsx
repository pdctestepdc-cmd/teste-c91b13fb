import { Route, Routes } from "react-router-dom";
import { AppShell } from "./components/AppShell";
import AlunosPage from "./pages/AlunosPage";
import ProfessoresPage from "./pages/ProfessoresPage";
import CursosPage from "./pages/CursosPage";
import MatriculasPage from "./pages/MatriculasPage";
import AulasPage from "./pages/AulasPage";
import DashboardPage from "./pages/DashboardPage";

export default function App() {
  return (
    <AppShell brand={`Gerenciador de Cursos de Línguas`} links={[{"label":"Início","to":"/"},{"label":"Alunos","to":"/alunos"},{"label":"Professores","to":"/professors"},{"label":"Cursos","to":"/cursos"},{"label":"Matriculas","to":"/matriculas"},{"label":"Aulas","to":"/aulas"}]} layout="sidebar">
      <Routes>
          <Route path="/alunos" element={<AlunosPage />} />
          <Route path="/professors" element={<ProfessoresPage />} />
          <Route path="/cursos" element={<CursosPage />} />
          <Route path="/matriculas" element={<MatriculasPage />} />
          <Route path="/aulas" element={<AulasPage />} />
          <Route path="/" element={<DashboardPage />} />
      </Routes>
    </AppShell>
  );
}
