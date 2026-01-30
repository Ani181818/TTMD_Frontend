import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Task } from '../models/task.model';
import { TaskCreateDTO } from '../models/task-create.model';
import { TaskStatusUpdateDTO } from '../models/task-status-update.model';

@Injectable({
  providedIn: 'root'
})
export class TaskService {
  private readonly apiUrl = `${environment.apiUrl}/tasks`;

  constructor(private http: HttpClient) {}

  getTasksByProject(projectId: string): Observable<Task[]> {
    return this.http.get<Task[]>(`${this.apiUrl}/project/${projectId}`);
  }

  getTasksForUser(userId: string): Observable<Task[]> {
    return this.http.get<Task[]>(`${this.apiUrl}/user/${userId}`);
  }

  createTask(dto: TaskCreateDTO, pmUserId: string): Observable<Task> {
    return this.http.post<Task>(this.apiUrl, dto, {
      params: { pmUserId }
    });
  }

  assignTask(projectId: string, taskId: string, userId: string, pmUserId: string): Observable<Task> {
    return this.http.put<Task>(
      `${this.apiUrl}/${projectId}/${taskId}/assign/${userId}`,
      {},
      { params: { pmUserId } }
    );
  }

  updateStatus(dto: TaskStatusUpdateDTO, userId: string): Observable<Task> {
    return this.http.put<Task>(`${this.apiUrl}/status`, dto, {
      params: { userId }
    });
  }
}
