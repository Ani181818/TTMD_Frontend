export interface User {
  userId: string;
  name: string;
  role: 'ADMIN' | 'PM' | 'EMPLOYEE';
}
