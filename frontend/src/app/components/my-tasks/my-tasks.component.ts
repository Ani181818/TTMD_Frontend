import { Component, OnInit } from '@angular/core';
import { TaskService } from '../../services/task.service';
import { AuthService } from '../../services/auth.service';
import { Task } from '../../models/task.model';
import { TaskStatusUpdateDTO } from '../../models/task-status-update.model';

@Component({
  selector: 'app-my-tasks',
  templateUrl: './my-tasks.component.html',
  styleUrls: ['./my-tasks.component.scss']
})
export class MyTasksComponent implements OnInit {
  tasks: Task[] = [];
  loading = false;
  errorMessage = '';
  updatingTaskId: string | null = null;
  newStatus = '';

  constructor(
    private taskService: TaskService,
    public authService: AuthService
  ) {}

  ngOnInit(): void {
    this.loadTasks();
  }

  loadTasks(): void {
    const user = this.authService.getCurrentUser();
    if (!user?.userId) return;
    this.loading = true;
    this.errorMessage = '';
    this.taskService.getTasksForUser(user.userId).subscribe({
      next: (list) => {
        this.tasks = list;
        this.loading = false;
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || err?.message || 'Failed to load tasks';
        this.loading = false;
      }
    });
  }

  openUpdateStatus(task: Task): void {
    this.updatingTaskId = task.taskId;
    this.newStatus = task.status || 'TODO';
  }

  cancelUpdate(): void {
    this.updatingTaskId = null;
    this.newStatus = '';
  }

  updateStatus(): void {
    const user = this.authService.getCurrentUser();
    if (!user?.userId || !this.updatingTaskId) return;
    const dto: TaskStatusUpdateDTO = { taskId: this.updatingTaskId, status: this.newStatus };
    this.loading = true;
    this.errorMessage = '';
    this.taskService.updateStatus(dto, user.userId).subscribe({
      next: () => {
        this.loading = false;
        this.updatingTaskId = null;
        this.newStatus = '';
        this.loadTasks();
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || err?.message || 'Failed to update status';
        this.loading = false;
      }
    });
  }
}
