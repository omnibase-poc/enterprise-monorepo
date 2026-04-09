import { Uweb-bff } from '../models/web-bff.model';

export class Uweb-bffService {
  private items: Uweb-bff[] = [];

  async findAll(): Promise<Uweb-bff[]> {
    return this.items;
  }

  async findById(id: string): Promise<Uweb-bff | undefined> {
    return this.items.find(item => item.id === id);
  }

  async create(data: Omit<Uweb-bff, 'id'>): Promise<Uweb-bff> {
    const item: Uweb-bff = {
      id: Date.now().toString(),
      ...data,
      createdAt: new Date(),
      updatedAt: new Date(),
    };
    this.items.push(item);
    return item;
  }

  async update(id: string, data: Partial<Uweb-bff>): Promise<Uweb-bff | undefined> {
    const index = this.items.findIndex(item => item.id === id);
    if (index === -1) return undefined;

    this.items[index] = {
      ...this.items[index],
      ...data,
      updatedAt: new Date(),
    };
    return this.items[index];
  }

  async delete(id: string): Promise<void> {
    this.items = this.items.filter(item => item.id !== id);
  }
}
