export interface UserCreateDTO {
  userId: string;
  passWord: string;
  userName: string;
  role: 'ADMIN' | 'PM' | 'EMPLOYEE';
}
