export interface Product {
  id: number;
  categoryId: number;
  sku: string;
  name: string;
  description: string;
  price: number;
  quantityOnHand: number;
  quantityReserved: number;
  active: boolean;
  createdAt: string;
  updatedAt: string;
}
