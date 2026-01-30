export interface TaskCreateDTO {
  taskId: string;
  title: string;
  description?: string;
  deadline?: string;
  projectId: string;
  status?: string;
  assignedUserId?: string;
}
