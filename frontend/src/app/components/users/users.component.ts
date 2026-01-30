import { Component, OnInit } from '@angular/core';
import { UserService } from '../../services/user.service';
import { AuthService } from '../../services/auth.service';
import { User } from '../../models/user.model';
import { UserCreateDTO } from '../../models/user-create.model';

@Component({
  selector: 'app-users',
  templateUrl: './users.component.html',
  styleUrls: ['./users.component.scss']
})
export class UsersComponent implements OnInit {
  users: User[] = [];
  loading = false;
  errorMessage = '';
  showForm = false;
  formModel: UserCreateDTO = {
    userId: '',
    passWord: '',
    userName: '',
    role: 'EMPLOYEE'
  };

  constructor(
    private userService: UserService,
    public authService: AuthService
  ) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers(): void {
    this.loading = true;
    this.errorMessage = '';
    this.userService.getAllUsers().subscribe({
      next: (list) => {
        this.users = list;
        this.loading = false;
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || err?.message || 'Failed to load users';
        this.loading = false;
      }
    });
  }

  openCreate(): void {
    this.showForm = true;
    this.formModel = { userId: '', passWord: '', userName: '', role: 'EMPLOYEE' };
    this.errorMessage = '';
  }

  cancelCreate(): void {
    this.showForm = false;
  }

  createUser(): void {
    const admin = this.authService.getCurrentUser();
    if (!admin?.userId) return;
    if (!this.formModel.userId?.trim() || !this.formModel.passWord?.trim() || !this.formModel.userName?.trim()) {
      this.errorMessage = 'User ID, password and name are required.';
      return;
    }
    this.loading = true;
    this.errorMessage = '';
    this.userService.createUser(this.formModel, admin.userId).subscribe({
      next: () => {
        this.loading = false;
        this.showForm = false;
        this.loadUsers();
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || err?.message || 'Failed to create user';
        this.loading = false;
      }
    });
  }
}
