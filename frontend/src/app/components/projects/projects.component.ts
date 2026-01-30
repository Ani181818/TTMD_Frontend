import { Component, OnInit } from '@angular/core';
import { ProjectService } from '../../services/project.service';
import { AuthService } from '../../services/auth.service';
import { Project } from '../../models/project.model';
import { ProjectDTO } from '../../models/project-dto.model';

@Component({
  selector: 'app-projects',
  templateUrl: './projects.component.html',
  styleUrls: ['./projects.component.scss']
})
export class ProjectsComponent implements OnInit {
  projects: Project[] = [];
  loading = false;
  errorMessage = '';
  showForm = false;
  formModel: ProjectDTO = { projectName: '', projectDescription: '' };

  constructor(
    private projectService: ProjectService,
    public authService: AuthService
  ) {}

  ngOnInit(): void {
    this.loadProjects();
  }

  loadProjects(): void {
    this.loading = true;
    this.errorMessage = '';
    this.projectService.getAllProjects().subscribe({
      next: (list) => {
        this.projects = list;
        this.loading = false;
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || err?.message || 'Failed to load projects';
        this.loading = false;
      }
    });
  }

  openCreate(): void {
    this.showForm = true;
    this.formModel = { projectName: '', projectDescription: '' };
    this.errorMessage = '';
  }

  cancelCreate(): void {
    this.showForm = false;
  }

  createProject(): void {
    const admin = this.authService.getCurrentUser();
    if (!admin?.userId) return;
    if (!this.formModel.projectName?.trim()) {
      this.errorMessage = 'Project name is required.';
      return;
    }
    this.loading = true;
    this.errorMessage = '';
    this.projectService.createProject(this.formModel, admin.userId).subscribe({
      next: () => {
        this.loading = false;
        this.showForm = false;
        this.loadProjects();
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || err?.message || 'Failed to create project';
        this.loading = false;
      }
    });
  }
}
