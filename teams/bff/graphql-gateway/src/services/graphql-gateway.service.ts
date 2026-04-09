import { Ugraphql-gateway } from '../models/graphql-gateway.model';

export class Ugraphql-gatewayService {
  private items: Ugraphql-gateway[] = [];

  async findAll(): Promise<Ugraphql-gateway[]> {
    return this.items;
  }

  async findById(id: string): Promise<Ugraphql-gateway | undefined> {
    return this.items.find(item => item.id === id);
  }

  async create(data: Omit<Ugraphql-gateway, 'id'>): Promise<Ugraphql-gateway> {
    const item: Ugraphql-gateway = {
      id: Date.now().toString(),
      ...data,
      createdAt: new Date(),
      updatedAt: new Date(),
    };
    this.items.push(item);
    return item;
  }

  async update(id: string, data: Partial<Ugraphql-gateway>): Promise<Ugraphql-gateway | undefined> {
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
