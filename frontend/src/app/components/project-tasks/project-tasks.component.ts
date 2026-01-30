import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { TaskService } from '../../services/task.service';
import { UserService } from '../../services/user.service';
import { AuthService } from '../../services/auth.service';
import { Task } from '../../models/task.model';
import { TaskCreateDTO } from '../../models/task-create.model';
import { User } from '../../models/user.model';

@Component({
  selector: 'app-project-tasks',
  templateUrl: './project-tasks.component.html',
  styleUrls: ['./project-tasks.component.scss']
})
export class ProjectTasksComponent implements OnInit {
  projectId = '';
  projectName = '';
  tasks: Task[] = [];
  users: User[] = [];
  loading = false;
  errorMessage = '';
  showCreateForm = false;
  formModel: TaskCreateDTO = {
    taskId: '',
    title: '',
    description: '',
    deadline: undefined,
    projectId: ''
  };
  assigningTaskId: string | null = null;
  assignUserId = '';

  constructor(
    private route: ActivatedRoute,
    private taskService: TaskService,
    private userService: UserService,
    public authService: AuthService
  ) {}

  ngOnInit(): void {
    this.projectId = this.route.snapshot.paramMap.get('projectId') || '';
    if (!this.projectId) return;
    this.formModel.projectId = this.projectId;
    this.loadTasks();
    this.loadUsers();
  }

  private loadTasks(): void {
    this.loading = true;
    this.errorMessage = '';
    this.taskService.getTasksByProject(this.projectId).subscribe({
      next: (list) => {
        this.tasks = list;
        if (list.length && list[0].project) {
          this.projectName = list[0].project.projectName;
        }
        this.loading = false;
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || err?.message || 'Failed to load tasks';
        this.loading = false;
      }
    });
  }

  private loadUsers(): void {
    this.userService.getAllUsers().subscribe({
      next: (list) => this.users = list,
      error: () => this.users = []
    });
  }

  openCreateForm(): void {
    this.showCreateForm = true;
    this.formModel = {
      taskId: 'TASK-' + Date.now(),
      title: '',
      description: '',
      deadline: undefined,
      projectId: this.projectId
    };
    this.errorMessage = '';
  }

  cancelCreate(): void {
    this.showCreateForm = false;
  }

  createTask(): void {
    const pm = this.authService.getCurrentUser();
    if (!pm?.userId || !this.formModel.title?.trim()) {
      this.errorMessage = 'Title is required.';
      return;
    }
    this.loading = true;
    this.errorMessage = '';
    this.taskService.createTask(this.formModel, pm.userId).subscribe({
      next: () => {
        this.loading = false;
        this.showCreateForm = false;
        this.loadTasks();
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || err?.message || 'Failed to create task';
        this.loading = false;
      }
    });
  }

  openAssign(task: Task): void {
    this.assigningTaskId = task.taskId;
    this.assignUserId = task.assignedUser?.userId || '';
  }

  cancelAssign(): void {
    this.assigningTaskId = null;
    this.assignUserId = '';
  }

  assignTask(): void {
    const pm = this.authService.getCurrentUser();
    if (!pm?.userId || !this.assigningTaskId || !this.assignUserId) {
      this.errorMessage = 'Please select a user to assign.';
      return;
    }
    this.loading = true;
    this.errorMessage = '';
    this.taskService.assignTask(this.projectId, this.assigningTaskId, this.assignUserId, pm.userId).subscribe({
      next: () => {
        this.loading = false;
        this.assigningTaskId = null;
        this.assignUserId = '';
        this.loadTasks();
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || err?.message || 'Failed to assign task';
        this.loading = false;
      }
    });
  }
}
