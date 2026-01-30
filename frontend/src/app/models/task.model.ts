import { Project } from './project.model';
import { User } from './user.model';

export interface Task {
  taskId: string;
  title: string;
  status: string;
  deadline?: string;
  description?: string;
  project: Project;
  assignedUser?: User;
}
